package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.text.Text;

/** A consolidation digest. Its code is unique within a tenant. */
public final class ConsolidationDigest {
    private final String code;
    private final String title;
    private final int graceDays;
    private int endsAt;
    private final double ratio;
    private final String fiscalPeriod;
    private final boolean archived;
    private ConsolidationDigestStatus status;

    public ConsolidationDigest(
            String code,
            String title,
            int graceDays,
            int endsAt,
            double ratio,
            String fiscalPeriod,
            boolean archived,
            ConsolidationDigestStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.endsAt = endsAt;
        this.ratio = ratio;
        this.fiscalPeriod = fiscalPeriod;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getRatio() {
        return ratio;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public boolean isArchived() {
        return archived;
    }

    public ConsolidationDigestStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationDigestStatus status) {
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

    public boolean canMoveTo(ConsolidationDigestStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == ConsolidationDigestStatus.REVOKED || next == ConsolidationDigestStatus.EXPIRED;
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

    public void moveTo(ConsolidationDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedValue() {
        return Math.round((double) graceDays * (double) endsAt * 100.0) / 100.0;
    }

    public ConsolidationDigest copy() {
        return new ConsolidationDigest(code, title, graceDays, endsAt, ratio, fiscalPeriod, archived, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
