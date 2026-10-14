package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.text.Text;

/** A pending journal baseline as the journal team keeps it. */
public final class PendingJournalBaseline {
    private final String code;
    private final String name;
    private String glAccount;
    private String entityCode;
    private final double interestRate;
    private double approvalLimit;
    private final int valueDate;
    private final String title;
    private PendingJournalBaselineStatus status;

    public PendingJournalBaseline(
            String code,
            String name,
            String glAccount,
            String entityCode,
            double interestRate,
            double approvalLimit,
            int valueDate,
            String title,
            PendingJournalBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.entityCode = entityCode;
        this.interestRate = interestRate;
        this.approvalLimit = approvalLimit;
        this.valueDate = valueDate;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getTitle() {
        return title;
    }

    public PendingJournalBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(PendingJournalBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingJournalBaselineStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PendingJournalBaselineStatus.REVOKED || next == PendingJournalBaselineStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == PendingJournalBaselineStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingJournalBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending journal baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netValue() {
        return Math.round(((double) valueDate - approvalLimit) * 100.0) / 100.0;
    }

    public PendingJournalBaseline copy() {
        return new PendingJournalBaseline(
                code,
                name,
                glAccount,
                entityCode,
                interestRate,
                approvalLimit,
                valueDate,
                title,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
