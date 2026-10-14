package com.acme.finance.credit.collateral.agreement;

import com.acme.finance.kit.text.Text;

/** One collateral review, with what the planners need to act on it. */
public final class CollateralReview {
    private final String code;
    private final String title;
    private int revision;
    private final double principal;
    private final String phone;
    private final double ratio;
    private final int windowDays;
    private final int graceDays;
    private final int version;
    private CollateralReviewStatus status;

    public CollateralReview(
            String code,
            String title,
            int revision,
            double principal,
            String phone,
            double ratio,
            int windowDays,
            int graceDays,
            int version,
            CollateralReviewStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.principal = principal;
        this.phone = phone;
        this.ratio = ratio;
        this.windowDays = windowDays;
        this.graceDays = graceDays;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getPhone() {
        return phone;
    }

    public double getRatio() {
        return ratio;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getVersion() {
        return version;
    }

    public CollateralReviewStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralReviewStatus status) {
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

    public boolean canMoveTo(CollateralReviewStatus next) {
        switch (status) {
            case NEW -> {
                return next == CollateralReviewStatus.RUNNING || next == CollateralReviewStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == CollateralReviewStatus.FAILED;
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

    public void moveTo(CollateralReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveVolume() {
        return Math.round((principal - (double) windowDays) * 100.0) / 100.0;
    }

    public CollateralReview copy() {
        return new CollateralReview(
                code,
                title,
                revision,
                principal,
                phone,
                ratio,
                windowDays,
                graceDays,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
