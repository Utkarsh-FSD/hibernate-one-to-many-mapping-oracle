# hibernate-one-to-many-mapping-oracle
Java &amp; Hibernate ORM demo showing bidirectional @OneToMany / @ManyToOne entity mapping (Question &amp; Answers) with Lombok and Oracle Database XE.

# HibernateDay05 - One-to-Many & Many-to-One Mapping (Oracle XE)

A Java and Hibernate ORM project demonstrating bidirectional **`@OneToMany` / `@ManyToOne` entity mapping**, automatic primary key generation, Lombok integration, and **Oracle Database XE** persistence.

## Features
- **Entity & Table Mapping:** Maps `Question` to the `que_value` table and `Answers` to the `ans_value` table using `@Entity` and `@Table`.
- **Bidirectional Relationship:** Connects one `Question` to multiple `Answers` with `@OneToMany`, and links each answer back to its parent question using `@ManyToOne` and `@JoinColumn(name = "que_id")`.
- **Primary Key Generation:** Auto-generates primary keys (`que_id`, `ans_id`) using `@GeneratedValue(strategy = GenerationType.AUTO)`.
- **Infinite Loop Prevention:** Uses `@ToString.Exclude` on relationship fields to avoid `StackOverflowError` when printing objects with Lombok's `@Data`.
- **Oracle XE Configuration:** Connects to `jdbc:oracle:thin:@localhost:1521:xe` via `hibernate-cnf.xml` with `show_sql` enabled and `hbm2ddl.auto=update`.
- **Boilerplate Reduction:** Uses **Project Lombok** (`@Data`) for automatic getters, setters, and utility methods.

## Tech Stack
- **Language:** Java
- **ORM Framework:** Hibernate ORM (`7.3.11.Final`, Jakarta Persistence)
- **Database:** Oracle Database XE (`ojdbc8`)
- **Build Tool:** Maven
- **Utilities:** Project Lombok
- **IDE:** Eclipse IDE

## How to Run
1. **Clone the repository:**
   ```bash
   git clone [https://github.com/Utkarsh-FSD/hibernate-one-to-many-mapping-oracle.git](https://github.com/Utkarsh-FSD/hibernate-one-to-many-mapping-oracle.git)
