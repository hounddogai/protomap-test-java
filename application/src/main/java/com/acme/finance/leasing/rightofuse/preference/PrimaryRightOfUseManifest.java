package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.text.Text;

/** The record of a primary right of use manifest and its current status. */
public final class PrimaryRightOfUseManifest {
    private final String code;
    private String title;
    private int version;
    private final int durationMinutes;
    private int windowDays;
    private String ownerId;
    private int graceDays;
    private final int attempts;
    private final int retries;
    private PrimaryRightOfUseManifestStatus status;

    public PrimaryRightOfUseManifest(
            String code,
            String title,
            int version,
            int durationMinutes,
            int windowDays,
            String ownerId,
            int graceDays,
            int attempts,
            int retries,
            PrimaryRightOfUseManifestStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.durationMinutes = durationMinutes;
        this.windowDays = windowDays;
        this.ownerId = ownerId;
        this.graceDays = graceDays;
        this.attempts = attempts;
        this.retries = retries;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getRetries() {
        return retries;
    }

    public PrimaryRightOfUseManifestStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryRightOfUseManifestStatus status) {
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

    public boolean canMoveTo(PrimaryRightOfUseManifestStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == PrimaryRightOfUseManifestStatus.PUBLISHED || next == PrimaryRightOfUseManifestStatus.RETIRED;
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

    public void moveTo(PrimaryRightOfUseManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary right of use manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedValue() {
        return Math.round(((double) attempts - (double) windowDays) * 100.0) / 100.0;
    }

    public PrimaryRightOfUseManifest copy() {
        return new PrimaryRightOfUseManifest(
                code,
                title,
                version,
                durationMinutes,
                windowDays,
                ownerId,
                graceDays,
                attempts,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
