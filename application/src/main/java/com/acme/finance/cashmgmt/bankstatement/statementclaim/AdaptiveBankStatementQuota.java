package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive bank statement quota and its current status. */
public final class AdaptiveBankStatementQuota {
    private final String code;
    private String name;
    private final double budget;
    private String unit;
    private final String category;
    private int version;
    private final String ownerId;
    private final double ceiling;
    private int bookingDate;
    private final String source;
    private AdaptiveBankStatementQuotaStatus status;

    public AdaptiveBankStatementQuota(
            String code,
            String name,
            double budget,
            String unit,
            String category,
            int version,
            String ownerId,
            double ceiling,
            int bookingDate,
            String source,
            AdaptiveBankStatementQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.unit = unit;
        this.category = category;
        this.version = version;
        this.ownerId = ownerId;
        this.ceiling = ceiling;
        this.bookingDate = bookingDate;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBudget() {
        return budget;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getCategory() {
        return category;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getSource() {
        return source;
    }

    public AdaptiveBankStatementQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveBankStatementQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveBankStatementQuotaStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == AdaptiveBankStatementQuotaStatus.IN_PROGRESS || next == AdaptiveBankStatementQuotaStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == AdaptiveBankStatementQuotaStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveBankStatementQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive bank statement quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedTotal() {
        return Math.round(((double) version + ceiling) * 100.0) / 100.0;
    }

    public AdaptiveBankStatementQuota copy() {
        return new AdaptiveBankStatementQuota(
                code,
                name,
                budget,
                unit,
                category,
                version,
                ownerId,
                ceiling,
                bookingDate,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
