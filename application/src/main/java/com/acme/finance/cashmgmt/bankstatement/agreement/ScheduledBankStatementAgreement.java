package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.text.Text;

/** A scheduled bank statement agreement. Its code is unique within a tenant. */
public final class ScheduledBankStatementAgreement {
    private String code;
    private String label;
    private final String entityCode;
    private final double taxRate;
    private final double cost;
    private String contactEmail;
    private final String channel;
    private final int graceDays;
    private double score;
    private final String name;
    private final String summary;
    private ScheduledBankStatementAgreementStatus status;

    public ScheduledBankStatementAgreement(
            String code,
            String label,
            String entityCode,
            double taxRate,
            double cost,
            String contactEmail,
            String channel,
            int graceDays,
            double score,
            String name,
            String summary,
            ScheduledBankStatementAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.taxRate = taxRate;
        this.cost = cost;
        this.contactEmail = contactEmail;
        this.channel = channel;
        this.graceDays = graceDays;
        this.score = score;
        this.name = name;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getCost() {
        return cost;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getChannel() {
        return channel;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public String getSummary() {
        return summary;
    }

    public ScheduledBankStatementAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledBankStatementAgreementStatus status) {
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

    public boolean canMoveTo(ScheduledBankStatementAgreementStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ScheduledBankStatementAgreementStatus.WITHDRAWN;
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

    public void moveTo(ScheduledBankStatementAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled bank statement agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netValue() {
        return Math.round((taxRate - score) * 100.0) / 100.0;
    }

    public ScheduledBankStatementAgreement copy() {
        return new ScheduledBankStatementAgreement(
                code,
                label,
                entityCode,
                taxRate,
                cost,
                contactEmail,
                channel,
                graceDays,
                score,
                name,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
