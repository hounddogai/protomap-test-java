package com.acme.finance.credit.exposure.exposurebundle;

import com.acme.finance.kit.text.Text;

/** A adaptive exposure bundle as the exposure team keeps it. */
public final class AdaptiveExposureBundle {
    private final String code;
    private String title;
    private final double ceiling;
    private int expiresAt;
    private int endsAt;
    private final String entityCode;
    private final String summary;
    private AdaptiveExposureBundleStatus status;

    public AdaptiveExposureBundle(
            String code,
            String title,
            double ceiling,
            int expiresAt,
            int endsAt,
            String entityCode,
            String summary,
            AdaptiveExposureBundleStatus status) {
        this.code = code;
        this.title = title;
        this.ceiling = ceiling;
        this.expiresAt = expiresAt;
        this.endsAt = endsAt;
        this.entityCode = entityCode;
        this.summary = summary;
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

    public double getCeiling() {
        return ceiling;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getSummary() {
        return summary;
    }

    public AdaptiveExposureBundleStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveExposureBundleStatus status) {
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

    public boolean canMoveTo(AdaptiveExposureBundleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AdaptiveExposureBundleStatus.VALIDATED || next == AdaptiveExposureBundleStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == AdaptiveExposureBundleStatus.PUBLISHED || next == AdaptiveExposureBundleStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveExposureBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive exposure bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedTotal() {
        return Math.round(((double) endsAt - ceiling) * 100.0) / 100.0;
    }

    public AdaptiveExposureBundle copy() {
        return new AdaptiveExposureBundle(code, title, ceiling, expiresAt, endsAt, entityCode, summary, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
