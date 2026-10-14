package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.text.Text;

/** A bank statement exception as the bank statement team keeps it. */
public final class BankStatementException {
    private final String code;
    private final String title;
    private final boolean archived;
    private final String label;
    private final double ceiling;
    private final String costCenter;
    private final String invoiceRef;
    private final String counterparty;
    private final String unit;
    private BankStatementExceptionStatus status;

    public BankStatementException(
            String code,
            String title,
            boolean archived,
            String label,
            double ceiling,
            String costCenter,
            String invoiceRef,
            String counterparty,
            String unit,
            BankStatementExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.label = label;
        this.ceiling = ceiling;
        this.costCenter = costCenter;
        this.invoiceRef = invoiceRef;
        this.counterparty = counterparty;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getLabel() {
        return label;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getUnit() {
        return unit;
    }

    public BankStatementExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BankStatementExceptionStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == BankStatementExceptionStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return ceiling;
    }

    public BankStatementException copy() {
        return new BankStatementException(
                code,
                title,
                archived,
                label,
                ceiling,
                costCenter,
                invoiceRef,
                counterparty,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
