package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.kit.text.Text;

/** A cash position slot as the cash position team keeps it. */
public final class CashPositionSlot {
    private String code;
    private String title;
    private final double budget;
    private final String country;
    private final String costCenter;
    private double amount;
    private final String checksum;
    private final String description;
    private final double exposure;
    private CashPositionSlotStatus status;

    public CashPositionSlot(
            String code,
            String title,
            double budget,
            String country,
            String costCenter,
            double amount,
            String checksum,
            String description,
            double exposure,
            CashPositionSlotStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.country = country;
        this.costCenter = costCenter;
        this.amount = amount;
        this.checksum = checksum;
        this.description = description;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getBudget() {
        return budget;
    }

    public String getCountry() {
        return country;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getDescription() {
        return description;
    }

    public double getExposure() {
        return exposure;
    }

    public CashPositionSlotStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionSlotStatus status) {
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

    public boolean canMoveTo(CashPositionSlotStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == CashPositionSlotStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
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

    public void moveTo(CashPositionSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "cash position slot", code);
    }

    public double weightedLoad() {
        return Math.round((amount + exposure) * 100.0) / 100.0;
    }

    public CashPositionSlot copy() {
        return new CashPositionSlot(
                code,
                title,
                budget,
                country,
                costCenter,
                amount,
                checksum,
                description,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
