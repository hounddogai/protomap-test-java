package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.kit.text.Text;

/** A legacy exposure variance. Its code is unique within a tenant. */
public final class LegacyExposureVariance {
    private final String code;
    private final String name;
    private final boolean pinned;
    private int version;
    private final int valueDate;
    private final String source;
    private final int windowDays;
    private final double principal;
    private final int priority;
    private LegacyExposureVarianceStatus status;

    public LegacyExposureVariance(
            String code,
            String name,
            boolean pinned,
            int version,
            int valueDate,
            String source,
            int windowDays,
            double principal,
            int priority,
            LegacyExposureVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.pinned = pinned;
        this.version = version;
        this.valueDate = valueDate;
        this.source = source;
        this.windowDays = windowDays;
        this.principal = principal;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getSource() {
        return source;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getPriority() {
        return priority;
    }

    public LegacyExposureVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyExposureVarianceStatus status) {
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

    public boolean canMoveTo(LegacyExposureVarianceStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == LegacyExposureVarianceStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyExposureVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy exposure variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedLoad() {
        return Math.round(((double) version - (double) windowDays) * 100.0) / 100.0;
    }

    public LegacyExposureVariance copy() {
        return new LegacyExposureVariance(
                code,
                name,
                pinned,
                version,
                valueDate,
                source,
                windowDays,
                principal,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
