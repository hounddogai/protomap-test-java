package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.text.Text;

/** A capped attestation notice as the attestation team keeps it. */
public final class CappedAttestationNotice {
    private final String code;
    private final String name;
    private final String counterparty;
    private final String checksum;
    private final int graceDays;
    private final double amount;
    private int endsAt;
    private final String unit;
    private final String phone;
    private final String fiscalPeriod;
    private final String reviewer;
    private CappedAttestationNoticeStatus status;

    public CappedAttestationNotice(
            String code,
            String name,
            String counterparty,
            String checksum,
            int graceDays,
            double amount,
            int endsAt,
            String unit,
            String phone,
            String fiscalPeriod,
            String reviewer,
            CappedAttestationNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.counterparty = counterparty;
        this.checksum = checksum;
        this.graceDays = graceDays;
        this.amount = amount;
        this.endsAt = endsAt;
        this.unit = unit;
        this.phone = phone;
        this.fiscalPeriod = fiscalPeriod;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getAmount() {
        return amount;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getUnit() {
        return unit;
    }

    public String getPhone() {
        return phone;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getReviewer() {
        return reviewer;
    }

    public CappedAttestationNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(CappedAttestationNoticeStatus status) {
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

    public boolean canMoveTo(CappedAttestationNoticeStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == CappedAttestationNoticeStatus.DONE || next == CappedAttestationNoticeStatus.FAILED;
            }
            case DONE -> {
                return next == CappedAttestationNoticeStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CappedAttestationNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped attestation notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveLoad() {
        return Math.round((double) graceDays * (double) endsAt * 100.0) / 100.0;
    }

    public CappedAttestationNotice copy() {
        return new CappedAttestationNotice(
                code,
                name,
                counterparty,
                checksum,
                graceDays,
                amount,
                endsAt,
                unit,
                phone,
                fiscalPeriod,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
