package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.kit.text.Text;

/** A withholding profile. Its code is unique within a tenant. */
public final class WithholdingProfile {
    private String code;
    private String title;
    private final double interestRate;
    private final double score;
    private final String checksum;
    private int graceDays;
    private int version;
    private int expiresAt;
    private final String locale;
    private final int windowDays;
    private final String label;
    private WithholdingProfileStatus status;

    public WithholdingProfile(
            String code,
            String title,
            double interestRate,
            double score,
            String checksum,
            int graceDays,
            int version,
            int expiresAt,
            String locale,
            int windowDays,
            String label,
            WithholdingProfileStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.score = score;
        this.checksum = checksum;
        this.graceDays = graceDays;
        this.version = version;
        this.expiresAt = expiresAt;
        this.locale = locale;
        this.windowDays = windowDays;
        this.label = label;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getScore() {
        return score;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getLocale() {
        return locale;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getLabel() {
        return label;
    }

    public WithholdingProfileStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingProfileStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WithholdingProfileStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == WithholdingProfileStatus.COMPLETED || next == WithholdingProfileStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WithholdingProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveValue() {
        return Math.round(((double) version + (double) graceDays) * 100.0) / 100.0;
    }

    public WithholdingProfile copy() {
        return new WithholdingProfile(
                code,
                title,
                interestRate,
                score,
                checksum,
                graceDays,
                version,
                expiresAt,
                locale,
                windowDays,
                label,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
