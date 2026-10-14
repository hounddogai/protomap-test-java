package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.text.Text;

/** A global fund slot as the fund team keeps it. */
public final class GlobalFundSlot {
    private final String code;
    private final String label;
    private final int durationMinutes;
    private final double score;
    private final String region;
    private final String notes;
    private final String entityCode;
    private final double floorValue;
    private final String source;
    private GlobalFundSlotStatus status;

    public GlobalFundSlot(
            String code,
            String label,
            int durationMinutes,
            double score,
            String region,
            String notes,
            String entityCode,
            double floorValue,
            String source,
            GlobalFundSlotStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.score = score;
        this.region = region;
        this.notes = notes;
        this.entityCode = entityCode;
        this.floorValue = floorValue;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getScore() {
        return score;
    }

    public String getRegion() {
        return region;
    }

    public String getNotes() {
        return notes;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getSource() {
        return source;
    }

    public GlobalFundSlotStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalFundSlotStatus status) {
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

    public boolean canMoveTo(GlobalFundSlotStatus next) {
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
                return next == GlobalFundSlotStatus.RUNNING || next == GlobalFundSlotStatus.DONE;
            }
            case RUNNING -> {
                return next == GlobalFundSlotStatus.FAILED;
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

    public void moveTo(GlobalFundSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global fund slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedLoad() {
        return Math.round(score * (double) durationMinutes * 100.0) / 100.0;
    }

    public GlobalFundSlot copy() {
        return new GlobalFundSlot(
                code,
                label,
                durationMinutes,
                score,
                region,
                notes,
                entityCode,
                floorValue,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
