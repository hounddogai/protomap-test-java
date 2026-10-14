package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.text.Text;

/** The record of a cash position baseline and its current status. */
public final class CashPositionBaseline {
    private String code;
    private final String name;
    private final double taxRate;
    private int createdAt;
    private String country;
    private String ownerId;
    private CashPositionBaselineStatus status;

    public CashPositionBaseline(
            String code,
            String name,
            double taxRate,
            int createdAt,
            String country,
            String ownerId,
            CashPositionBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.createdAt = createdAt;
        this.country = country;
        this.ownerId = ownerId;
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

    public double getTaxRate() {
        return taxRate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public CashPositionBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CashPositionBaselineStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == CashPositionBaselineStatus.ACTIVE;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == CashPositionBaselineStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedVolume() {
        return Math.round(taxRate * (double) createdAt * 100.0) / 100.0;
    }

    public CashPositionBaseline copy() {
        return new CashPositionBaseline(code, name, taxRate, createdAt, country, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
