package com.acme.finance.closeops.elimination.quota;

import com.acme.finance.kit.text.Text;

/** The record of a elimination digest and its current status. */
public final class EliminationDigest {
    private String code;
    private final String name;
    private int endsAt;
    private final double margin;
    private String currency;
    private final String title;
    private final double taxRate;
    private int durationMinutes;
    private final boolean archived;
    private final double discount;
    private int revision;
    private EliminationDigestStatus status;

    public EliminationDigest(
            String code,
            String name,
            int endsAt,
            double margin,
            String currency,
            String title,
            double taxRate,
            int durationMinutes,
            boolean archived,
            double discount,
            int revision,
            EliminationDigestStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.margin = margin;
        this.currency = currency;
        this.title = title;
        this.taxRate = taxRate;
        this.durationMinutes = durationMinutes;
        this.archived = archived;
        this.discount = discount;
        this.revision = revision;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getMargin() {
        return margin;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getTitle() {
        return title;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getDiscount() {
        return discount;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public EliminationDigestStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(EliminationDigestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == EliminationDigestStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(EliminationDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "elimination digest", code);
    }

    public double projectedTotal() {
        return Math.round((discount - (double) revision) * 100.0) / 100.0;
    }

    public EliminationDigest copy() {
        return new EliminationDigest(
                code,
                name,
                endsAt,
                margin,
                currency,
                title,
                taxRate,
                durationMinutes,
                archived,
                discount,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
