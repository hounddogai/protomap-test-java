package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.text.Text;

/** One template summary, with what the planners need to act on it. */
public final class TemplateSummary {
    private String code;
    private final String label;
    private String costCenter;
    private String unit;
    private final boolean archived;
    private int version;
    private TemplateSummaryStatus status;

    public TemplateSummary(
            String code,
            String label,
            String costCenter,
            String unit,
            boolean archived,
            int version,
            TemplateSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.unit = unit;
        this.archived = archived;
        this.version = version;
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

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public TemplateSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateSummaryStatus status) {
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

    public boolean canMoveTo(TemplateSummaryStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == TemplateSummaryStatus.GRANTED || next == TemplateSummaryStatus.REVOKED;
            }
            case GRANTED -> {
                return next == TemplateSummaryStatus.REVOKED || next == TemplateSummaryStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TemplateSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return (double) version;
    }

    public TemplateSummary copy() {
        return new TemplateSummary(code, label, costCenter, unit, archived, version, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
