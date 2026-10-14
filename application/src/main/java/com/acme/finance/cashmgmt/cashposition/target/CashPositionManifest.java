package com.acme.finance.cashmgmt.cashposition.target;

import com.acme.finance.kit.text.Text;

/** A cash position manifest as the cash position team keeps it. */
public final class CashPositionManifest {
    private String code;
    private String name;
    private String title;
    private final String reviewer;
    private final double exposure;
    private int endsAt;
    private CashPositionManifestStatus status;

    public CashPositionManifest(
            String code,
            String name,
            String title,
            String reviewer,
            double exposure,
            int endsAt,
            CashPositionManifestStatus status) {
        this.code = code;
        this.name = name;
        this.title = title;
        this.reviewer = reviewer;
        this.exposure = exposure;
        this.endsAt = endsAt;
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getExposure() {
        return exposure;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public CashPositionManifestStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionManifestStatus status) {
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

    public boolean canMoveTo(CashPositionManifestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CashPositionManifestStatus.VALIDATED;
            }
            case VALIDATED -> {
                return next == CashPositionManifestStatus.PUBLISHED;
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

    public void moveTo(CashPositionManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedTotal() {
        return Math.round((exposure - (double) endsAt) * 100.0) / 100.0;
    }

    public CashPositionManifest copy() {
        return new CashPositionManifest(code, name, title, reviewer, exposure, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
