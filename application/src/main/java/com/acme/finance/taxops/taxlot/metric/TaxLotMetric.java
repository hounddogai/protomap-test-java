package com.acme.finance.taxops.taxlot.metric;

import com.acme.finance.kit.text.Text;

/** A tax lot metric. Its code is unique within a tenant. */
public final class TaxLotMetric {
    private String code;
    private final String name;
    private String segment;
    private String timezone;
    private int revision;
    private final boolean visible;
    private final String summary;
    private TaxLotMetricStatus status;

    public TaxLotMetric(
            String code,
            String name,
            String segment,
            String timezone,
            int revision,
            boolean visible,
            String summary,
            TaxLotMetricStatus status) {
        this.code = code;
        this.name = name;
        this.segment = segment;
        this.timezone = timezone;
        this.revision = revision;
        this.visible = visible;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getSummary() {
        return summary;
    }

    public TaxLotMetricStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotMetricStatus status) {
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

    public boolean canMoveTo(TaxLotMetricStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == TaxLotMetricStatus.DRAINING;
            }
            case READY -> {
                return next == TaxLotMetricStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxLotMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "tax lot metric", code);
    }

    public double measuredValue() {
        return (double) revision;
    }

    public TaxLotMetric copy() {
        return new TaxLotMetric(code, name, segment, timezone, revision, visible, summary, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
