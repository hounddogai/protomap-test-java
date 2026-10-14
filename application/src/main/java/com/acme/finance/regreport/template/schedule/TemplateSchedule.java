package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.text.Text;

/** A template schedule. Its code is unique within a tenant. */
public final class TemplateSchedule {
    private String code;
    private String title;
    private final String country;
    private final double budget;
    private final int tenorDays;
    private final String label;
    private final String summary;
    private TemplateScheduleStatus status;

    public TemplateSchedule(
            String code,
            String title,
            String country,
            double budget,
            int tenorDays,
            String label,
            String summary,
            TemplateScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.budget = budget;
        this.tenorDays = tenorDays;
        this.label = label;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCountry() {
        return country;
    }

    public double getBudget() {
        return budget;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getLabel() {
        return label;
    }

    public String getSummary() {
        return summary;
    }

    public TemplateScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TemplateScheduleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == TemplateScheduleStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == TemplateScheduleStatus.COMPLETED || next == TemplateScheduleStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TemplateScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedTotal() {
        return Math.round(((double) tenorDays + budget) * 100.0) / 100.0;
    }

    public TemplateSchedule copy() {
        return new TemplateSchedule(code, title, country, budget, tenorDays, label, summary, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
