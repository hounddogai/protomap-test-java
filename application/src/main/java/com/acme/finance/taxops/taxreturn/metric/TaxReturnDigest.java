package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.text.Text;

/** A tax return digest. Its code is unique within a tenant. */
public final class TaxReturnDigest {
    private final String code;
    private String name;
    private String segment;
    private final int durationMinutes;
    private final double margin;
    private int valueDate;
    private final double floorValue;
    private final int capacity;
    private String summary;
    private TaxReturnDigestStatus status;

    public TaxReturnDigest(
            String code,
            String name,
            String segment,
            int durationMinutes,
            double margin,
            int valueDate,
            double floorValue,
            int capacity,
            String summary,
            TaxReturnDigestStatus status) {
        this.code = code;
        this.name = name;
        this.segment = segment;
        this.durationMinutes = durationMinutes;
        this.margin = margin;
        this.valueDate = valueDate;
        this.floorValue = floorValue;
        this.capacity = capacity;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getMargin() {
        return margin;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public TaxReturnDigestStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxReturnDigestStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == TaxReturnDigestStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedValue() {
        return Math.round((double) valueDate * (double) durationMinutes * 100.0) / 100.0;
    }

    public TaxReturnDigest copy() {
        return new TaxReturnDigest(
                code,
                name,
                segment,
                durationMinutes,
                margin,
                valueDate,
                floorValue,
                capacity,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
