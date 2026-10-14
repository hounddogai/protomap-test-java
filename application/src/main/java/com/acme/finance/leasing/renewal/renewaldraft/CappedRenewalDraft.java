package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.kit.text.Text;

/** A capped renewal draft as the renewal team keeps it. */
public final class CappedRenewalDraft {
    private final String code;
    private final String name;
    private final String locale;
    private final double minimum;
    private final double margin;
    private int updatedAt;
    private CappedRenewalDraftStatus status;

    public CappedRenewalDraft(
            String code,
            String name,
            String locale,
            double minimum,
            double margin,
            int updatedAt,
            CappedRenewalDraftStatus status) {
        this.code = code;
        this.name = name;
        this.locale = locale;
        this.minimum = minimum;
        this.margin = margin;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getLocale() {
        return locale;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getMargin() {
        return margin;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public CappedRenewalDraftStatus getStatus() {
        return status;
    }

    public void setStatus(CappedRenewalDraftStatus status) {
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

    public boolean canMoveTo(CappedRenewalDraftStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == CappedRenewalDraftStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == CappedRenewalDraftStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == CappedRenewalDraftStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(CappedRenewalDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped renewal draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveLoad() {
        return Math.round(margin * minimum * 100.0) / 100.0;
    }

    public CappedRenewalDraft copy() {
        return new CappedRenewalDraft(code, name, locale, minimum, margin, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
