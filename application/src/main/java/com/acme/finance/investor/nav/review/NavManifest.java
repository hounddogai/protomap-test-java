package com.acme.finance.investor.nav.review;

import com.acme.finance.kit.text.Text;

/** One nav manifest, with what the planners need to act on it. */
public final class NavManifest {
    private final String code;
    private final String title;
    private int updatedAt;
    private final int startsAt;
    private final String ledgerCode;
    private final String category;
    private final double threshold;
    private NavManifestStatus status;

    public NavManifest(
            String code,
            String title,
            int updatedAt,
            int startsAt,
            String ledgerCode,
            String category,
            double threshold,
            NavManifestStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.startsAt = startsAt;
        this.ledgerCode = ledgerCode;
        this.category = category;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getCategory() {
        return category;
    }

    public double getThreshold() {
        return threshold;
    }

    public NavManifestStatus getStatus() {
        return status;
    }

    public void setStatus(NavManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NavManifestStatus next) {
        switch (status) {
            case IDLE -> {
                return next == NavManifestStatus.STOPPED;
            }
            case WARMING -> {
                return next == NavManifestStatus.READY;
            }
            case READY -> {
                return next == NavManifestStatus.DRAINING || next == NavManifestStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(NavManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedValue() {
        return Math.round(((double) updatedAt + (double) startsAt) * 100.0) / 100.0;
    }

    public NavManifest copy() {
        return new NavManifest(code, title, updatedAt, startsAt, ledgerCode, category, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
