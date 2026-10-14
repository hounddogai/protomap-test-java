package com.acme.finance.taxops.filing.claim;

import com.acme.finance.kit.text.Text;

/** A filing bundle. Its code is unique within a tenant. */
public final class FilingBundle {
    private String code;
    private String label;
    private final double weight;
    private final double amount;
    private final boolean pinned;
    private String source;
    private final String segment;
    private final String glAccount;
    private int tenorDays;
    private final int sequence;
    private FilingBundleStatus status;

    public FilingBundle(
            String code,
            String label,
            double weight,
            double amount,
            boolean pinned,
            String source,
            String segment,
            String glAccount,
            int tenorDays,
            int sequence,
            FilingBundleStatus status) {
        this.code = code;
        this.label = label;
        this.weight = weight;
        this.amount = amount;
        this.pinned = pinned;
        this.source = source;
        this.segment = segment;
        this.glAccount = glAccount;
        this.tenorDays = tenorDays;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getWeight() {
        return weight;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getSegment() {
        return segment;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public int getSequence() {
        return sequence;
    }

    public FilingBundleStatus getStatus() {
        return status;
    }

    public void setStatus(FilingBundleStatus status) {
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

    public boolean canMoveTo(FilingBundleStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == FilingBundleStatus.EXPIRED;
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

    public void moveTo(FilingBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedTotal() {
        return Math.round((amount - (double) sequence) * 100.0) / 100.0;
    }

    public FilingBundle copy() {
        return new FilingBundle(
                code,
                label,
                weight,
                amount,
                pinned,
                source,
                segment,
                glAccount,
                tenorDays,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
