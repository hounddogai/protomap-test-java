package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.text.Text;

/** A pending nexus manifest. Its code is unique within a tenant. */
public final class PendingNexusManifest {
    private final String code;
    private final String title;
    private final int bookingDate;
    private final int tenorDays;
    private final int graceDays;
    private final int attempts;
    private final int windowDays;
    private int createdAt;
    private final String locale;
    private final String country;
    private final double approvalLimit;
    private PendingNexusManifestStatus status;

    public PendingNexusManifest(
            String code,
            String title,
            int bookingDate,
            int tenorDays,
            int graceDays,
            int attempts,
            int windowDays,
            int createdAt,
            String locale,
            String country,
            double approvalLimit,
            PendingNexusManifestStatus status) {
        this.code = code;
        this.title = title;
        this.bookingDate = bookingDate;
        this.tenorDays = tenorDays;
        this.graceDays = graceDays;
        this.attempts = attempts;
        this.windowDays = windowDays;
        this.createdAt = createdAt;
        this.locale = locale;
        this.country = country;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getLocale() {
        return locale;
    }

    public String getCountry() {
        return country;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public PendingNexusManifestStatus getStatus() {
        return status;
    }

    public void setStatus(PendingNexusManifestStatus status) {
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

    public boolean canMoveTo(PendingNexusManifestStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == PendingNexusManifestStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == PendingNexusManifestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PendingNexusManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending nexus manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedTotal() {
        return Math.round(approvalLimit * (double) graceDays * 100.0) / 100.0;
    }

    public PendingNexusManifest copy() {
        return new PendingNexusManifest(
                code,
                title,
                bookingDate,
                tenorDays,
                graceDays,
                attempts,
                windowDays,
                createdAt,
                locale,
                country,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
