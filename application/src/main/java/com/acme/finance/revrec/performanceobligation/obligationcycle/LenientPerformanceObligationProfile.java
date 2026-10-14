package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.text.Text;

/** One lenient performance obligation profile, with what the planners need to act on it. */
public final class LenientPerformanceObligationProfile {
    private final String code;
    private String name;
    private final double principal;
    private final int tenorDays;
    private String entityCode;
    private LenientPerformanceObligationProfileStatus status;

    public LenientPerformanceObligationProfile(
            String code,
            String name,
            double principal,
            int tenorDays,
            String entityCode,
            LenientPerformanceObligationProfileStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.tenorDays = tenorDays;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public LenientPerformanceObligationProfileStatus getStatus() {
        return status;
    }

    public void setStatus(LenientPerformanceObligationProfileStatus status) {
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

    public boolean canMoveTo(LenientPerformanceObligationProfileStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LenientPerformanceObligationProfileStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == LenientPerformanceObligationProfileStatus.RESOLVED || next == LenientPerformanceObligationProfileStatus.REOPENED;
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
                return next == LenientPerformanceObligationProfileStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(LenientPerformanceObligationProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient performance obligation profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedTotal() {
        return Math.round(((double) tenorDays - principal) * 100.0) / 100.0;
    }

    public LenientPerformanceObligationProfile copy() {
        return new LenientPerformanceObligationProfile(code, name, principal, tenorDays, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
