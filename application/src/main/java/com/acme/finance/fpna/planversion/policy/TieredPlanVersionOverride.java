package com.acme.finance.fpna.planversion.policy;

import com.acme.finance.kit.text.Text;

/** A tiered plan version override. Its code is unique within a tenant. */
public final class TieredPlanVersionOverride {
    private final String code;
    private String title;
    private String locale;
    private String phone;
    private final boolean archived;
    private final boolean pinned;
    private double maximum;
    private TieredPlanVersionOverrideStatus status;

    public TieredPlanVersionOverride(
            String code,
            String title,
            String locale,
            String phone,
            boolean archived,
            boolean pinned,
            double maximum,
            TieredPlanVersionOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.phone = phone;
        this.archived = archived;
        this.pinned = pinned;
        this.maximum = maximum;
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

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public boolean isArchived() {
        return archived;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public TieredPlanVersionOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(TieredPlanVersionOverrideStatus status) {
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

    public boolean canMoveTo(TieredPlanVersionOverrideStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == TieredPlanVersionOverrideStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(TieredPlanVersionOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered plan version override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return maximum;
    }

    public TieredPlanVersionOverride copy() {
        return new TieredPlanVersionOverride(code, title, locale, phone, archived, pinned, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
