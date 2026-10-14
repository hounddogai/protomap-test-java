package com.acme.finance.spendctl.policybreach.mapping;

import com.acme.finance.kit.text.Text;

/** The record of a primary policy breach ledger and its current status. */
public final class PrimaryPolicyBreachLedger {
    private final String code;
    private final String title;
    private final String externalRef;
    private final String source;
    private final double ratio;
    private final double amount;
    private final String phone;
    private final String summary;
    private final boolean archived;
    private final int retries;
    private PrimaryPolicyBreachLedgerStatus status;

    public PrimaryPolicyBreachLedger(
            String code,
            String title,
            String externalRef,
            String source,
            double ratio,
            double amount,
            String phone,
            String summary,
            boolean archived,
            int retries,
            PrimaryPolicyBreachLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.externalRef = externalRef;
        this.source = source;
        this.ratio = ratio;
        this.amount = amount;
        this.phone = phone;
        this.summary = summary;
        this.archived = archived;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getSource() {
        return source;
    }

    public double getRatio() {
        return ratio;
    }

    public double getAmount() {
        return amount;
    }

    public String getPhone() {
        return phone;
    }

    public String getSummary() {
        return summary;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getRetries() {
        return retries;
    }

    public PrimaryPolicyBreachLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryPolicyBreachLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryPolicyBreachLedgerStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PrimaryPolicyBreachLedgerStatus.IN_REVIEW || next == PrimaryPolicyBreachLedgerStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == PrimaryPolicyBreachLedgerStatus.REOPENED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryPolicyBreachLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary policy breach ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "primary policy breach ledger", code);
    }

    public double adjustedLoad() {
        return Math.round(((double) retries - amount) * 100.0) / 100.0;
    }

    public PrimaryPolicyBreachLedger copy() {
        return new PrimaryPolicyBreachLedger(
                code,
                title,
                externalRef,
                source,
                ratio,
                amount,
                phone,
                summary,
                archived,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
