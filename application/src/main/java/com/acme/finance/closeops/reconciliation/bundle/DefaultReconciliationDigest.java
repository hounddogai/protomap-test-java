package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.text.Text;

/** One default reconciliation digest, with what the planners need to act on it. */
public final class DefaultReconciliationDigest {
    private String code;
    private String title;
    private String contactEmail;
    private final int durationMinutes;
    private final String timezone;
    private final String phone;
    private final int attempts;
    private final String description;
    private final boolean visible;
    private final String entityCode;
    private int batchSize;
    private DefaultReconciliationDigestStatus status;

    public DefaultReconciliationDigest(
            String code,
            String title,
            String contactEmail,
            int durationMinutes,
            String timezone,
            String phone,
            int attempts,
            String description,
            boolean visible,
            String entityCode,
            int batchSize,
            DefaultReconciliationDigestStatus status) {
        this.code = code;
        this.title = title;
        this.contactEmail = contactEmail;
        this.durationMinutes = durationMinutes;
        this.timezone = timezone;
        this.phone = phone;
        this.attempts = attempts;
        this.description = description;
        this.visible = visible;
        this.entityCode = entityCode;
        this.batchSize = batchSize;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getPhone() {
        return phone;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getDescription() {
        return description;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public DefaultReconciliationDigestStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultReconciliationDigestStatus status) {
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

    public boolean canMoveTo(DefaultReconciliationDigestStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == DefaultReconciliationDigestStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(DefaultReconciliationDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default reconciliation digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedVolume() {
        return Math.round(((double) durationMinutes - (double) attempts) * 100.0) / 100.0;
    }

    public DefaultReconciliationDigest copy() {
        return new DefaultReconciliationDigest(
                code,
                title,
                contactEmail,
                durationMinutes,
                timezone,
                phone,
                attempts,
                description,
                visible,
                entityCode,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
