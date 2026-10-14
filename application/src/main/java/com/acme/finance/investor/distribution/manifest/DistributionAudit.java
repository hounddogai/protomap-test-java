package com.acme.finance.investor.distribution.manifest;

import com.acme.finance.kit.text.Text;

/** One distribution audit, with what the planners need to act on it. */
public final class DistributionAudit {
    private final String code;
    private final String name;
    private final String counterparty;
    private final double maximum;
    private final double taxRate;
    private final int bookingDate;
    private final String description;
    private DistributionAuditStatus status;

    public DistributionAudit(
            String code,
            String name,
            String counterparty,
            double maximum,
            double taxRate,
            int bookingDate,
            String description,
            DistributionAuditStatus status) {
        this.code = code;
        this.name = name;
        this.counterparty = counterparty;
        this.maximum = maximum;
        this.taxRate = taxRate;
        this.bookingDate = bookingDate;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getDescription() {
        return description;
    }

    public DistributionAuditStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DistributionAuditStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == DistributionAuditStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(DistributionAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedVolume() {
        return Math.round(((double) bookingDate - taxRate) * 100.0) / 100.0;
    }

    public DistributionAudit copy() {
        return new DistributionAudit(code, name, counterparty, maximum, taxRate, bookingDate, description, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
