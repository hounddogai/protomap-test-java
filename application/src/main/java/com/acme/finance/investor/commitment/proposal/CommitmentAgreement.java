package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.text.Text;

/** One commitment agreement, with what the planners need to act on it. */
public final class CommitmentAgreement {
    private String code;
    private final String label;
    private final String contactEmail;
    private final String glAccount;
    private final String timezone;
    private double cost;
    private final String category;
    private final int valueDate;
    private CommitmentAgreementStatus status;

    public CommitmentAgreement(
            String code,
            String label,
            String contactEmail,
            String glAccount,
            String timezone,
            double cost,
            String category,
            int valueDate,
            CommitmentAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.contactEmail = contactEmail;
        this.glAccount = glAccount;
        this.timezone = timezone;
        this.cost = cost;
        this.category = category;
        this.valueDate = valueDate;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getCategory() {
        return category;
    }

    public int getValueDate() {
        return valueDate;
    }

    public CommitmentAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentAgreementStatus status) {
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

    public boolean canMoveTo(CommitmentAgreementStatus next) {
        switch (status) {
            case IDLE -> {
                return next == CommitmentAgreementStatus.WARMING || next == CommitmentAgreementStatus.STOPPED;
            }
            case WARMING -> {
                return next == CommitmentAgreementStatus.DRAINING || next == CommitmentAgreementStatus.STOPPED;
            }
            case READY -> {
                return next == CommitmentAgreementStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CommitmentAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "commitment agreement", code);
    }

    public double weightedLoad() {
        return Math.round((cost - (double) valueDate) * 100.0) / 100.0;
    }

    public CommitmentAgreement copy() {
        return new CommitmentAgreement(
                code,
                label,
                contactEmail,
                glAccount,
                timezone,
                cost,
                category,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
