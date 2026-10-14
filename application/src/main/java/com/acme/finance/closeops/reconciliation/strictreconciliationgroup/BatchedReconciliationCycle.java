package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.text.Text;

/** A batched reconciliation cycle. Its code is unique within a tenant. */
public final class BatchedReconciliationCycle {
    private String code;
    private final String label;
    private String segment;
    private String counterparty;
    private final int limit;
    private final String fiscalPeriod;
    private BatchedReconciliationCycleStatus status;

    public BatchedReconciliationCycle(
            String code,
            String label,
            String segment,
            String counterparty,
            int limit,
            String fiscalPeriod,
            BatchedReconciliationCycleStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.counterparty = counterparty;
        this.limit = limit;
        this.fiscalPeriod = fiscalPeriod;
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

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public int getLimit() {
        return limit;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public BatchedReconciliationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedReconciliationCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedReconciliationCycleStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedReconciliationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched reconciliation cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return (double) limit;
    }

    public BatchedReconciliationCycle copy() {
        return new BatchedReconciliationCycle(code, label, segment, counterparty, limit, fiscalPeriod, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
