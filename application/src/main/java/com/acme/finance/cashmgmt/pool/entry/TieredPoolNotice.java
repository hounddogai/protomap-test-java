package com.acme.finance.cashmgmt.pool.entry;

import com.acme.finance.kit.text.Text;

/** A tiered pool notice. Its code is unique within a tenant. */
public final class TieredPoolNotice {
    private String code;
    private String name;
    private final boolean archived;
    private double fxRate;
    private final String locale;
    private int version;
    private final boolean pinned;
    private final int priority;
    private TieredPoolNoticeStatus status;

    public TieredPoolNotice(
            String code,
            String name,
            boolean archived,
            double fxRate,
            String locale,
            int version,
            boolean pinned,
            int priority,
            TieredPoolNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.fxRate = fxRate;
        this.locale = locale;
        this.version = version;
        this.pinned = pinned;
        this.priority = priority;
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

    public void setName(String name) {
        this.name = name;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getLocale() {
        return locale;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getPriority() {
        return priority;
    }

    public TieredPoolNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(TieredPoolNoticeStatus status) {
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

    public boolean canMoveTo(TieredPoolNoticeStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == TieredPoolNoticeStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(TieredPoolNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered pool notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "tiered pool notice", code);
    }

    public double weightedTotal() {
        return Math.round((fxRate + (double) version) * 100.0) / 100.0;
    }

    public TieredPoolNotice copy() {
        return new TieredPoolNotice(code, name, archived, fxRate, locale, version, pinned, priority, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
