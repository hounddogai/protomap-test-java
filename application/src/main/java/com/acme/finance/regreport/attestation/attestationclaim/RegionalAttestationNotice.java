package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.text.Text;

/** The record of a regional attestation notice and its current status. */
public final class RegionalAttestationNotice {
    private final String code;
    private final String title;
    private final double amount;
    private final String label;
    private int startsAt;
    private final double margin;
    private RegionalAttestationNoticeStatus status;

    public RegionalAttestationNotice(
            String code,
            String title,
            double amount,
            String label,
            int startsAt,
            double margin,
            RegionalAttestationNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.amount = amount;
        this.label = label;
        this.startsAt = startsAt;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getAmount() {
        return amount;
    }

    public String getLabel() {
        return label;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getMargin() {
        return margin;
    }

    public RegionalAttestationNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalAttestationNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalAttestationNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == RegionalAttestationNoticeStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalAttestationNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional attestation notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveVolume() {
        return Math.round((double) startsAt * margin * 100.0) / 100.0;
    }

    public RegionalAttestationNotice copy() {
        return new RegionalAttestationNotice(code, title, amount, label, startsAt, margin, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
