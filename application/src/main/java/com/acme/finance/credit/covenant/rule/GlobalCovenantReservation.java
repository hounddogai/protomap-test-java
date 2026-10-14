package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.text.Text;

/** A global covenant reservation. Its code is unique within a tenant. */
public final class GlobalCovenantReservation {
    private final String code;
    private final String name;
    private final String label;
    private final int graceDays;
    private int updatedAt;
    private final boolean active;
    private final String phone;
    private final int limit;
    private final double taxRate;
    private final String ownerId;
    private final int tenorDays;
    private GlobalCovenantReservationStatus status;

    public GlobalCovenantReservation(
            String code,
            String name,
            String label,
            int graceDays,
            int updatedAt,
            boolean active,
            String phone,
            int limit,
            double taxRate,
            String ownerId,
            int tenorDays,
            GlobalCovenantReservationStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.graceDays = graceDays;
        this.updatedAt = updatedAt;
        this.active = active;
        this.phone = phone;
        this.limit = limit;
        this.taxRate = taxRate;
        this.ownerId = ownerId;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getLabel() {
        return label;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public boolean isActive() {
        return active;
    }

    public String getPhone() {
        return phone;
    }

    public int getLimit() {
        return limit;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public GlobalCovenantReservationStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalCovenantReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalCovenantReservationStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == GlobalCovenantReservationStatus.APPROVED || next == GlobalCovenantReservationStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalCovenantReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global covenant reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "global covenant reservation", code);
    }

    public double projectedValue() {
        return Math.round((taxRate - (double) updatedAt) * 100.0) / 100.0;
    }

    public GlobalCovenantReservation copy() {
        return new GlobalCovenantReservation(
                code,
                name,
                label,
                graceDays,
                updatedAt,
                active,
                phone,
                limit,
                taxRate,
                ownerId,
                tenorDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
