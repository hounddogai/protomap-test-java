package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.text.Text;

/** A capped limit breach template. Its code is unique within a tenant. */
public final class CappedLimitBreachTemplate {
    private final String code;
    private final String label;
    private String source;
    private final double fxRate;
    private final boolean pinned;
    private final String summary;
    private int valueDate;
    private CappedLimitBreachTemplateStatus status;

    public CappedLimitBreachTemplate(
            String code,
            String label,
            String source,
            double fxRate,
            boolean pinned,
            String summary,
            int valueDate,
            CappedLimitBreachTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.fxRate = fxRate;
        this.pinned = pinned;
        this.summary = summary;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getFxRate() {
        return fxRate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getSummary() {
        return summary;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public CappedLimitBreachTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(CappedLimitBreachTemplateStatus status) {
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

    public boolean canMoveTo(CappedLimitBreachTemplateStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == CappedLimitBreachTemplateStatus.PUBLISHED || next == CappedLimitBreachTemplateStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == CappedLimitBreachTemplateStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CappedLimitBreachTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped limit breach template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "capped limit breach template", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) valueDate - fxRate) * 100.0) / 100.0;
    }

    public CappedLimitBreachTemplate copy() {
        return new CappedLimitBreachTemplate(code, label, source, fxRate, pinned, summary, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
