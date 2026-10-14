package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.text.Text;

/** A scheduled purchase card bundle as the purchase card team keeps it. */
public final class ScheduledPurchaseCardBundle {
    private String code;
    private String name;
    private String counterparty;
    private int revision;
    private String unit;
    private ScheduledPurchaseCardBundleStatus status;

    public ScheduledPurchaseCardBundle(
            String code,
            String name,
            String counterparty,
            int revision,
            String unit,
            ScheduledPurchaseCardBundleStatus status) {
        this.code = code;
        this.name = name;
        this.counterparty = counterparty;
        this.revision = revision;
        this.unit = unit;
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

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public ScheduledPurchaseCardBundleStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledPurchaseCardBundleStatus status) {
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

    public boolean canMoveTo(ScheduledPurchaseCardBundleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ScheduledPurchaseCardBundleStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == ScheduledPurchaseCardBundleStatus.PUBLISHED || next == ScheduledPurchaseCardBundleStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == ScheduledPurchaseCardBundleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledPurchaseCardBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled purchase card bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "scheduled purchase card bundle", code);
    }

    public double measuredValue() {
        return (double) revision;
    }

    public ScheduledPurchaseCardBundle copy() {
        return new ScheduledPurchaseCardBundle(code, name, counterparty, revision, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
