package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.text.Text;

/** The record of a tiered capital call digest and its current status. */
public final class TieredCapitalCallDigest {
    private final String code;
    private final String label;
    private final String channel;
    private final double margin;
    private int version;
    private final double amount;
    private final String glAccount;
    private int endsAt;
    private final double threshold;
    private TieredCapitalCallDigestStatus status;

    public TieredCapitalCallDigest(
            String code,
            String label,
            String channel,
            double margin,
            int version,
            double amount,
            String glAccount,
            int endsAt,
            double threshold,
            TieredCapitalCallDigestStatus status) {
        this.code = code;
        this.label = label;
        this.channel = channel;
        this.margin = margin;
        this.version = version;
        this.amount = amount;
        this.glAccount = glAccount;
        this.endsAt = endsAt;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChannel() {
        return channel;
    }

    public double getMargin() {
        return margin;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getAmount() {
        return amount;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public TieredCapitalCallDigestStatus getStatus() {
        return status;
    }

    public void setStatus(TieredCapitalCallDigestStatus status) {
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

    public boolean canMoveTo(TieredCapitalCallDigestStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == TieredCapitalCallDigestStatus.PUBLISHED || next == TieredCapitalCallDigestStatus.RETIRED;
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

    public void moveTo(TieredCapitalCallDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered capital call digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveTotal() {
        return Math.round(((double) version - amount) * 100.0) / 100.0;
    }

    public TieredCapitalCallDigest copy() {
        return new TieredCapitalCallDigest(
                code,
                label,
                channel,
                margin,
                version,
                amount,
                glAccount,
                endsAt,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
