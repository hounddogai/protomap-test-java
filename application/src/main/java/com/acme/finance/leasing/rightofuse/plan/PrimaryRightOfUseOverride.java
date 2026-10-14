package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.kit.text.Text;

/** One primary right of use override, with what the planners need to act on it. */
public final class PrimaryRightOfUseOverride {
    private String code;
    private String title;
    private String phone;
    private String entityCode;
    private final String ownerId;
    private int expiresAt;
    private final String ledgerCode;
    private final int tenorDays;
    private final boolean approved;
    private final String channel;
    private PrimaryRightOfUseOverrideStatus status;

    public PrimaryRightOfUseOverride(
            String code,
            String title,
            String phone,
            String entityCode,
            String ownerId,
            int expiresAt,
            String ledgerCode,
            int tenorDays,
            boolean approved,
            String channel,
            PrimaryRightOfUseOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.entityCode = entityCode;
        this.ownerId = ownerId;
        this.expiresAt = expiresAt;
        this.ledgerCode = ledgerCode;
        this.tenorDays = tenorDays;
        this.approved = approved;
        this.channel = channel;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getChannel() {
        return channel;
    }

    public PrimaryRightOfUseOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryRightOfUseOverrideStatus status) {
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

    public boolean canMoveTo(PrimaryRightOfUseOverrideStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PrimaryRightOfUseOverrideStatus.GRANTED || next == PrimaryRightOfUseOverrideStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == PrimaryRightOfUseOverrideStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryRightOfUseOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary right of use override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "primary right of use override", code);
    }

    public double effectiveLoad() {
        return Math.round(((double) tenorDays - (double) expiresAt) * 100.0) / 100.0;
    }

    public PrimaryRightOfUseOverride copy() {
        return new PrimaryRightOfUseOverride(
                code,
                title,
                phone,
                entityCode,
                ownerId,
                expiresAt,
                ledgerCode,
                tenorDays,
                approved,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
