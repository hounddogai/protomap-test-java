package com.acme.finance.investor.fund.recorditem;

import com.acme.finance.kit.text.Text;

/** The record of a fund schedule and its current status. */
public final class FundSchedule {
    private String code;
    private String label;
    private int sequence;
    private String costCenter;
    private final String notes;
    private FundScheduleStatus status;

    public FundSchedule(
            String code,
            String label,
            int sequence,
            String costCenter,
            String notes,
            FundScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.sequence = sequence;
        this.costCenter = costCenter;
        this.notes = notes;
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

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getNotes() {
        return notes;
    }

    public FundScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(FundScheduleStatus status) {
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

    public boolean canMoveTo(FundScheduleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == FundScheduleStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == FundScheduleStatus.REVOKED || next == FundScheduleStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == FundScheduleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(FundScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return (double) sequence;
    }

    public FundSchedule copy() {
        return new FundSchedule(code, label, sequence, costCenter, notes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
