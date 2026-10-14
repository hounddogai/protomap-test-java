package com.acme.finance.revrec.billing.group;

import com.acme.finance.kit.text.Text;

/** The record of a billing group and its current status. */
public final class BillingGroup {
    private String code;
    private final String title;
    private final String phone;
    private final double fxRate;
    private String ledgerCode;
    private BillingGroupStatus status;

    public BillingGroup(
            String code,
            String title,
            String phone,
            double fxRate,
            String ledgerCode,
            BillingGroupStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.fxRate = fxRate;
        this.ledgerCode = ledgerCode;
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

    public String getPhone() {
        return phone;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public BillingGroupStatus getStatus() {
        return status;
    }

    public void setStatus(BillingGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BillingGroupStatus next) {
        switch (status) {
            case IDLE -> {
                return next == BillingGroupStatus.STOPPED;
            }
            case WARMING -> {
                return next == BillingGroupStatus.READY;
            }
            case READY -> {
                return next == BillingGroupStatus.STOPPED;
            }
            case DRAINING -> {
                return next == BillingGroupStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(BillingGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return fxRate;
    }

    public BillingGroup copy() {
        return new BillingGroup(code, title, phone, fxRate, ledgerCode, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
