package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.text.Text;

/** The record of a commitment score and its current status. */
public final class CommitmentScore {
    private String code;
    private final String label;
    private String costCenter;
    private final String contactEmail;
    private final int valueDate;
    private final String invoiceRef;
    private final String ledgerCode;
    private final String counterparty;
    private CommitmentScoreStatus status;

    public CommitmentScore(
            String code,
            String label,
            String costCenter,
            String contactEmail,
            int valueDate,
            String invoiceRef,
            String ledgerCode,
            String counterparty,
            CommitmentScoreStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.contactEmail = contactEmail;
        this.valueDate = valueDate;
        this.invoiceRef = invoiceRef;
        this.ledgerCode = ledgerCode;
        this.counterparty = counterparty;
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

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public CommitmentScoreStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentScoreStatus status) {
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

    public boolean canMoveTo(CommitmentScoreStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == CommitmentScoreStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == CommitmentScoreStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CommitmentScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return (double) valueDate;
    }

    public CommitmentScore copy() {
        return new CommitmentScore(
                code,
                label,
                costCenter,
                contactEmail,
                valueDate,
                invoiceRef,
                ledgerCode,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
