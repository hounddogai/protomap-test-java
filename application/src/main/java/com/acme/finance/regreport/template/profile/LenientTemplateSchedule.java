package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.text.Text;

/** One lenient template schedule, with what the planners need to act on it. */
public final class LenientTemplateSchedule {
    private String code;
    private String title;
    private final boolean archived;
    private int tenorDays;
    private String label;
    private LenientTemplateScheduleStatus status;

    public LenientTemplateSchedule(
            String code,
            String title,
            boolean archived,
            int tenorDays,
            String label,
            LenientTemplateScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.tenorDays = tenorDays;
        this.label = label;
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

    public boolean isArchived() {
        return archived;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public LenientTemplateScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(LenientTemplateScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientTemplateScheduleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == LenientTemplateScheduleStatus.REJECTED || next == LenientTemplateScheduleStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == LenientTemplateScheduleStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == LenientTemplateScheduleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LenientTemplateScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient template schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return (double) tenorDays;
    }

    public LenientTemplateSchedule copy() {
        return new LenientTemplateSchedule(code, title, archived, tenorDays, label, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
