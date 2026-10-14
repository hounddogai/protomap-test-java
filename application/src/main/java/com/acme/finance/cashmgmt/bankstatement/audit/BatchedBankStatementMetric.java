package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.text.Text;

/** A batched bank statement metric. Its code is unique within a tenant. */
public final class BatchedBankStatementMetric {
    private final String code;
    private final String name;
    private final String unit;
    private final boolean visible;
    private final String source;
    private final double amount;
    private BatchedBankStatementMetricStatus status;

    public BatchedBankStatementMetric(
            String code,
            String name,
            String unit,
            boolean visible,
            String source,
            double amount,
            BatchedBankStatementMetricStatus status) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.visible = visible;
        this.source = source;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getUnit() {
        return unit;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getSource() {
        return source;
    }

    public double getAmount() {
        return amount;
    }

    public BatchedBankStatementMetricStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedBankStatementMetricStatus status) {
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

    public boolean canMoveTo(BatchedBankStatementMetricStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == BatchedBankStatementMetricStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(BatchedBankStatementMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched bank statement metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return amount;
    }

    public BatchedBankStatementMetric copy() {
        return new BatchedBankStatementMetric(code, name, unit, visible, source, amount, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
