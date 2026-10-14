package com.acme.finance.leasing.lease.baseline;

import com.acme.finance.kit.text.Text;

/** A lease baseline as the lease team keeps it. */
public final class LeaseBaseline {
    private String code;
    private String name;
    private final String country;
    private String checksum;
    private final boolean active;
    private int createdAt;
    private final double taxRate;
    private final double cost;
    private final String ledgerCode;
    private final double discount;
    private final double margin;
    private LeaseBaselineStatus status;

    public LeaseBaseline(
            String code,
            String name,
            String country,
            String checksum,
            boolean active,
            int createdAt,
            double taxRate,
            double cost,
            String ledgerCode,
            double discount,
            double margin,
            LeaseBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.checksum = checksum;
        this.active = active;
        this.createdAt = createdAt;
        this.taxRate = taxRate;
        this.cost = cost;
        this.ledgerCode = ledgerCode;
        this.discount = discount;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public boolean isActive() {
        return active;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getCost() {
        return cost;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getDiscount() {
        return discount;
    }

    public double getMargin() {
        return margin;
    }

    public LeaseBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LeaseBaselineStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == LeaseBaselineStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LeaseBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedExposure() {
        return Math.round((margin - cost) * 100.0) / 100.0;
    }

    public LeaseBaseline copy() {
        return new LeaseBaseline(
                code,
                name,
                country,
                checksum,
                active,
                createdAt,
                taxRate,
                cost,
                ledgerCode,
                discount,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
