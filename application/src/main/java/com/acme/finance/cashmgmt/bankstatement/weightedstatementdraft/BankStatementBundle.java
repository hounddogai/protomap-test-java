package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.text.Text;

/** A bank statement bundle. Its code is unique within a tenant. */
public final class BankStatementBundle {
    private final String code;
    private final String label;
    private double amount;
    private final boolean pinned;
    private double margin;
    private String source;
    private BankStatementBundleStatus status;

    public BankStatementBundle(
            String code,
            String label,
            double amount,
            boolean pinned,
            double margin,
            String source,
            BankStatementBundleStatus status) {
        this.code = code;
        this.label = label;
        this.amount = amount;
        this.pinned = pinned;
        this.margin = margin;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public BankStatementBundleStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementBundleStatus status) {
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

    public boolean canMoveTo(BankStatementBundleStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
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

    public void moveTo(BankStatementBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netVolume() {
        return Math.round((amount - margin) * 100.0) / 100.0;
    }

    public BankStatementBundle copy() {
        return new BankStatementBundle(code, label, amount, pinned, margin, source, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
