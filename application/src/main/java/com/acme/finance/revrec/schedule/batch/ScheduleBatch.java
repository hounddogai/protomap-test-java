package com.acme.finance.revrec.schedule.batch;

import com.acme.finance.kit.text.Text;

/** A schedule batch. Its code is unique within a tenant. */
public final class ScheduleBatch {
    private String code;
    private String label;
    private final String ledgerCode;
    private final boolean approved;
    private final double floorValue;
    private ScheduleBatchStatus status;

    public ScheduleBatch(
            String code,
            String label,
            String ledgerCode,
            boolean approved,
            double floorValue,
            ScheduleBatchStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.approved = approved;
        this.floorValue = floorValue;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public ScheduleBatchStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduleBatchStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ScheduleBatchStatus.GRANTED || next == ScheduleBatchStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == ScheduleBatchStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduleBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "schedule batch", code);
    }

    public double measuredValue() {
        return floorValue;
    }

    public ScheduleBatch copy() {
        return new ScheduleBatch(code, label, ledgerCode, approved, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
