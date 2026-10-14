package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.text.Text;

/** A legacy right of use preference. Its code is unique within a tenant. */
public final class LegacyRightOfUsePreference {
    private String code;
    private final String title;
    private String name;
    private double floorValue;
    private final boolean pinned;
    private LegacyRightOfUsePreferenceStatus status;

    public LegacyRightOfUsePreference(
            String code,
            String title,
            String name,
            double floorValue,
            boolean pinned,
            LegacyRightOfUsePreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.floorValue = floorValue;
        this.pinned = pinned;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public boolean isPinned() {
        return pinned;
    }

    public LegacyRightOfUsePreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyRightOfUsePreferenceStatus status) {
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

    public boolean canMoveTo(LegacyRightOfUsePreferenceStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == LegacyRightOfUsePreferenceStatus.REOPENED || next == LegacyRightOfUsePreferenceStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == LegacyRightOfUsePreferenceStatus.REOPENED || next == LegacyRightOfUsePreferenceStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == LegacyRightOfUsePreferenceStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(LegacyRightOfUsePreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy right of use preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return floorValue;
    }

    public LegacyRightOfUsePreference copy() {
        return new LegacyRightOfUsePreference(code, title, name, floorValue, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
