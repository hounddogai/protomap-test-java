package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.text.Text;

/** One renewal quota, with what the planners need to act on it. */
public final class RenewalQuota {
    private final String code;
    private final String title;
    private int expiresAt;
    private final double approvalLimit;
    private final int createdAt;
    private final String locale;
    private final String glAccount;
    private final String phone;
    private final boolean pinned;
    private final int retries;
    private int version;
    private RenewalQuotaStatus status;

    public RenewalQuota(
            String code,
            String title,
            int expiresAt,
            double approvalLimit,
            int createdAt,
            String locale,
            String glAccount,
            String phone,
            boolean pinned,
            int retries,
            int version,
            RenewalQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.approvalLimit = approvalLimit;
        this.createdAt = createdAt;
        this.locale = locale;
        this.glAccount = glAccount;
        this.phone = phone;
        this.pinned = pinned;
        this.retries = retries;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public String getLocale() {
        return locale;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getRetries() {
        return retries;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public RenewalQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalQuotaStatus status) {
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

    public boolean canMoveTo(RenewalQuotaStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == RenewalQuotaStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == RenewalQuotaStatus.COMPLETED || next == RenewalQuotaStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == RenewalQuotaStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(RenewalQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "renewal quota", code);
    }

    public double projectedValue() {
        return Math.round((approvalLimit + (double) version) * 100.0) / 100.0;
    }

    public RenewalQuota copy() {
        return new RenewalQuota(
                code,
                title,
                expiresAt,
                approvalLimit,
                createdAt,
                locale,
                glAccount,
                phone,
                pinned,
                retries,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
