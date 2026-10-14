package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.text.Text;

/** A bank statement group. Its code is unique within a tenant. */
public final class BankStatementGroup {
    private final String code;
    private String label;
    private String source;
    private final boolean active;
    private final double exposure;
    private int revision;
    private final double cost;
    private BankStatementGroupStatus status;

    public BankStatementGroup(
            String code,
            String label,
            String source,
            boolean active,
            double exposure,
            int revision,
            double cost,
            BankStatementGroupStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.active = active;
        this.exposure = exposure;
        this.revision = revision;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public boolean isActive() {
        return active;
    }

    public double getExposure() {
        return exposure;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getCost() {
        return cost;
    }

    public BankStatementGroupStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementGroupStatus status) {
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

    public boolean canMoveTo(BankStatementGroupStatus next) {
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
                return next == BankStatementGroupStatus.DONE;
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

    public void moveTo(BankStatementGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round((cost - exposure) * 100.0) / 100.0;
    }

    public BankStatementGroup copy() {
        return new BankStatementGroup(code, label, source, active, exposure, revision, cost, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
