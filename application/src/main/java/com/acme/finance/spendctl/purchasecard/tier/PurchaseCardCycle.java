package com.acme.finance.spendctl.purchasecard.tier;

import com.acme.finance.kit.text.Text;

/** The record of a purchase card cycle and its current status. */
public final class PurchaseCardCycle {
    private final String code;
    private final String name;
    private final int priority;
    private final int graceDays;
    private final String checksum;
    private final String phone;
    private final String fiscalPeriod;
    private final String summary;
    private final double ceiling;
    private final double rate;
    private PurchaseCardCycleStatus status;

    public PurchaseCardCycle(
            String code,
            String name,
            int priority,
            int graceDays,
            String checksum,
            String phone,
            String fiscalPeriod,
            String summary,
            double ceiling,
            double rate,
            PurchaseCardCycleStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.graceDays = graceDays;
        this.checksum = checksum;
        this.phone = phone;
        this.fiscalPeriod = fiscalPeriod;
        this.summary = summary;
        this.ceiling = ceiling;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getPhone() {
        return phone;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getSummary() {
        return summary;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getRate() {
        return rate;
    }

    public PurchaseCardCycleStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardCycleStatus status) {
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

    public boolean canMoveTo(PurchaseCardCycleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PurchaseCardCycleStatus.REJECTED;
            }
            case APPROVED -> {
                return next == PurchaseCardCycleStatus.REJECTED;
            }
            case REJECTED -> {
                return next == PurchaseCardCycleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "purchase card cycle", code);
    }

    public double weightedExposure() {
        return Math.round(((double) priority + rate) * 100.0) / 100.0;
    }

    public PurchaseCardCycle copy() {
        return new PurchaseCardCycle(
                code,
                name,
                priority,
                graceDays,
                checksum,
                phone,
                fiscalPeriod,
                summary,
                ceiling,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
