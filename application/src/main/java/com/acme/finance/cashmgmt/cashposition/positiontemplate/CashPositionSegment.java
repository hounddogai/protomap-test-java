package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import com.acme.finance.kit.text.Text;

/** The record of a cash position segment and its current status. */
public final class CashPositionSegment {
    private final String code;
    private String title;
    private int graceDays;
    private final double exposure;
    private String source;
    private final boolean visible;
    private String name;
    private final String entityCode;
    private CashPositionSegmentStatus status;

    public CashPositionSegment(
            String code,
            String title,
            int graceDays,
            double exposure,
            String source,
            boolean visible,
            String name,
            String entityCode,
            CashPositionSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.exposure = exposure;
        this.source = source;
        this.visible = visible;
        this.name = name;
        this.entityCode = entityCode;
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

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public double getExposure() {
        return exposure;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public CashPositionSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionSegmentStatus status) {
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

    public boolean canMoveTo(CashPositionSegmentStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == CashPositionSegmentStatus.REOPENED || next == CashPositionSegmentStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CashPositionSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netExposure() {
        return Math.round((exposure - (double) graceDays) * 100.0) / 100.0;
    }

    public CashPositionSegment copy() {
        return new CashPositionSegment(code, title, graceDays, exposure, source, visible, name, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
