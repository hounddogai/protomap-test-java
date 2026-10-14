package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled filing ledger and its current status. */
public final class ScheduledFilingLedger {
    private final String code;
    private String title;
    private String region;
    private final int priority;
    private final int limit;
    private final String ownerId;
    private final boolean pinned;
    private double discount;
    private double taxRate;
    private ScheduledFilingLedgerStatus status;

    public ScheduledFilingLedger(
            String code,
            String title,
            String region,
            int priority,
            int limit,
            String ownerId,
            boolean pinned,
            double discount,
            double taxRate,
            ScheduledFilingLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.priority = priority;
        this.limit = limit;
        this.ownerId = ownerId;
        this.pinned = pinned;
        this.discount = discount;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getPriority() {
        return priority;
    }

    public int getLimit() {
        return limit;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public ScheduledFilingLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledFilingLedgerStatus status) {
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

    public boolean canMoveTo(ScheduledFilingLedgerStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ScheduledFilingLedgerStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ScheduledFilingLedgerStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ScheduledFilingLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled filing ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveVolume() {
        return Math.round(((double) limit + (double) priority) * 100.0) / 100.0;
    }

    public ScheduledFilingLedger copy() {
        return new ScheduledFilingLedger(
                code,
                title,
                region,
                priority,
                limit,
                ownerId,
                pinned,
                discount,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
