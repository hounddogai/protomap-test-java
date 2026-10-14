package com.acme.finance.spendctl.approvalchain.window;

import com.acme.finance.kit.text.Text;

/** A approval chain window. Its code is unique within a tenant. */
public final class ApprovalChainWindow {
    private final String code;
    private final String label;
    private final double fxRate;
    private String phone;
    private int revision;
    private final double amount;
    private String externalRef;
    private int startsAt;
    private final String country;
    private final int createdAt;
    private ApprovalChainWindowStatus status;

    public ApprovalChainWindow(
            String code,
            String label,
            double fxRate,
            String phone,
            int revision,
            double amount,
            String externalRef,
            int startsAt,
            String country,
            int createdAt,
            ApprovalChainWindowStatus status) {
        this.code = code;
        this.label = label;
        this.fxRate = fxRate;
        this.phone = phone;
        this.revision = revision;
        this.amount = amount;
        this.externalRef = externalRef;
        this.startsAt = startsAt;
        this.country = country;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getAmount() {
        return amount;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getCountry() {
        return country;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public ApprovalChainWindowStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainWindowStatus status) {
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

    public boolean canMoveTo(ApprovalChainWindowStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ApprovalChainWindowStatus.READY;
            }
            case READY -> {
                return next == ApprovalChainWindowStatus.DRAINING || next == ApprovalChainWindowStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ApprovalChainWindowStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedExposure() {
        return Math.round(((double) startsAt - (double) createdAt) * 100.0) / 100.0;
    }

    public ApprovalChainWindow copy() {
        return new ApprovalChainWindow(
                code,
                label,
                fxRate,
                phone,
                revision,
                amount,
                externalRef,
                startsAt,
                country,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
