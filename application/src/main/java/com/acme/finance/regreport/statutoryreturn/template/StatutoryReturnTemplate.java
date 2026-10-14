package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.text.Text;

/** A statutory return template. Its code is unique within a tenant. */
public final class StatutoryReturnTemplate {
    private final String code;
    private String title;
    private final int priority;
    private final String entityCode;
    private final int retries;
    private final String summary;
    private double threshold;
    private StatutoryReturnTemplateStatus status;

    public StatutoryReturnTemplate(
            String code,
            String title,
            int priority,
            String entityCode,
            int retries,
            String summary,
            double threshold,
            StatutoryReturnTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.priority = priority;
        this.entityCode = entityCode;
        this.retries = retries;
        this.summary = summary;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPriority() {
        return priority;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getRetries() {
        return retries;
    }

    public String getSummary() {
        return summary;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public StatutoryReturnTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StatutoryReturnTemplateStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == StatutoryReturnTemplateStatus.REOPENED || next == StatutoryReturnTemplateStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == StatutoryReturnTemplateStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "statutory return template", code);
    }

    public double netLoad() {
        return Math.round(threshold * (double) priority * 100.0) / 100.0;
    }

    public StatutoryReturnTemplate copy() {
        return new StatutoryReturnTemplate(code, title, priority, entityCode, retries, summary, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
