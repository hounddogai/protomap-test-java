package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.text.Text;

/** A template cycle as the template team keeps it. */
public final class TemplateCycle {
    private final String code;
    private String title;
    private final int limit;
    private final String externalRef;
    private int priority;
    private String timezone;
    private TemplateCycleStatus status;

    public TemplateCycle(
            String code,
            String title,
            int limit,
            String externalRef,
            int priority,
            String timezone,
            TemplateCycleStatus status) {
        this.code = code;
        this.title = title;
        this.limit = limit;
        this.externalRef = externalRef;
        this.priority = priority;
        this.timezone = timezone;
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

    public int getLimit() {
        return limit;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public TemplateCycleStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateCycleStatus status) {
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

    public boolean canMoveTo(TemplateCycleStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == TemplateCycleStatus.PUBLISHED || next == TemplateCycleStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == TemplateCycleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(TemplateCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveLoad() {
        return Math.round(((double) priority + (double) limit) * 100.0) / 100.0;
    }

    public TemplateCycle copy() {
        return new TemplateCycle(code, title, limit, externalRef, priority, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
