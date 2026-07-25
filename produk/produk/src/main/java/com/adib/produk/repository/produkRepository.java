package com.adib.produk.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.adib.produk.model.produk;
@Repository

public interface produkRepository extends JpaRepository<produk, Long> {

}