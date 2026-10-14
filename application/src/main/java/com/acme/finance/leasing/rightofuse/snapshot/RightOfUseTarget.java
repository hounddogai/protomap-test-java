package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.kit.text.Text;

/** A right of use target. Its code is unique within a tenant. */
public final class RightOfUseTarget {
    private String code;
    private String name;
    private final double margin;
    private String timezone;
    private int graceDays;
    private String contactEmail;
    private int updatedAt;
    private final String ledgerCode;
    private final boolean active;
    private RightOfUseTargetStatus status;

    public RightOfUseTarget(
            String code,
            String name,
            double margin,
            String timezone,
            int graceDays,
            String contactEmail,
            int updatedAt,
            String ledgerCode,
            boolean active,
            RightOfUseTargetStatus status) {
        this.code = code;
        this.name = name;
        this.margin = margin;
        this.timezone = timezone;
        this.graceDays = graceDays;
        this.contactEmail = contactEmail;
        this.updatedAt = updatedAt;
        this.ledgerCode = ledgerCode;
        this.active = active;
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

    public double getMargin() {
        return margin;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public boolean isActive() {
        return active;
    }

    public RightOfUseTargetStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseTargetStatus status) {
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

    public boolean canMoveTo(RightOfUseTargetStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == RightOfUseTargetStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round(((double) graceDays + margin) * 100.0) / 100.0;
    }

    public RightOfUseTarget copy() {
        return new RightOfUseTarget(
                code,
                name,
                margin,
                timezone,
                graceDays,
                contactEmail,
                updatedAt,
                ledgerCode,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
