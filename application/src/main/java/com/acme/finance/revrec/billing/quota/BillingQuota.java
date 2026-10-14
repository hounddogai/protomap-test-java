package com.acme.finance.revrec.billing.quota;

import com.acme.finance.kit.text.Text;

/** A billing quota. Its code is unique within a tenant. */
public final class BillingQuota {
    private String code;
    private String title;
    private int version;
    private final String reviewer;
    private final int revision;
    private int createdAt;
    private BillingQuotaStatus status;

    public BillingQuota(
            String code,
            String title,
            int version,
            String reviewer,
            int revision,
            int createdAt,
            BillingQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.reviewer = reviewer;
        this.revision = revision;
        this.createdAt = createdAt;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getRevision() {
        return revision;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public BillingQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(BillingQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BillingQuotaStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BillingQuotaStatus.GRANTED;
            }
            case GRANTED -> {
                return next == BillingQuotaStatus.REVOKED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BillingQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedExposure() {
        return Math.round(((double) revision + (double) createdAt) * 100.0) / 100.0;
    }

    public BillingQuota copy() {
        return new BillingQuota(code, title, version, reviewer, revision, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
