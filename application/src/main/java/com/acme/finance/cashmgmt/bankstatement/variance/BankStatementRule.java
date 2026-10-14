package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.text.Text;

/** A bank statement rule. Its code is unique within a tenant. */
public final class BankStatementRule {
    private String code;
    private String label;
    private String externalRef;
    private String segment;
    private int batchSize;
    private BankStatementRuleStatus status;

    public BankStatementRule(
            String code,
            String label,
            String externalRef,
            String segment,
            int batchSize,
            BankStatementRuleStatus status) {
        this.code = code;
        this.label = label;
        this.externalRef = externalRef;
        this.segment = segment;
        this.batchSize = batchSize;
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

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public BankStatementRuleStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementRuleStatus status) {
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

    public boolean canMoveTo(BankStatementRuleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == BankStatementRuleStatus.REJECTED;
            }
            case REJECTED -> {
                return next == BankStatementRuleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(BankStatementRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return (double) batchSize;
    }

    public BankStatementRule copy() {
        return new BankStatementRule(code, label, externalRef, segment, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
