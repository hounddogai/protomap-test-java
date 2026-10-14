package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.text.Text;

/** One contract template, with what the planners need to act on it. */
public final class ContractTemplate {
    private String code;
    private String label;
    private final double interestRate;
    private final String reviewer;
    private String ledgerCode;
    private ContractTemplateStatus status;

    public ContractTemplate(
            String code,
            String label,
            double interestRate,
            String reviewer,
            String ledgerCode,
            ContractTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.interestRate = interestRate;
        this.reviewer = reviewer;
        this.ledgerCode = ledgerCode;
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

    public double getInterestRate() {
        return interestRate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public ContractTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(ContractTemplateStatus status) {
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

    public boolean canMoveTo(ContractTemplateStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ContractTemplateStatus.RESOLVED || next == ContractTemplateStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == ContractTemplateStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ContractTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return interestRate;
    }

    public ContractTemplate copy() {
        return new ContractTemplate(code, label, interestRate, reviewer, ledgerCode, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
