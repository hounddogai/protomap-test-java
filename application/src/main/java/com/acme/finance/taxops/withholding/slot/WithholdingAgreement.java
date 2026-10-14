package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.text.Text;

/** A withholding agreement as the withholding team keeps it. */
public final class WithholdingAgreement {
    private final String code;
    private String name;
    private final double threshold;
    private final String title;
    private final int limit;
    private final String segment;
    private final String category;
    private WithholdingAgreementStatus status;

    public WithholdingAgreement(
            String code,
            String name,
            double threshold,
            String title,
            int limit,
            String segment,
            String category,
            WithholdingAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.threshold = threshold;
        this.title = title;
        this.limit = limit;
        this.segment = segment;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getTitle() {
        return title;
    }

    public int getLimit() {
        return limit;
    }

    public String getSegment() {
        return segment;
    }

    public String getCategory() {
        return category;
    }

    public WithholdingAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingAgreementStatus status) {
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

    public boolean canMoveTo(WithholdingAgreementStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == WithholdingAgreementStatus.REVOKED;
            }
            case REVOKED -> {
                return next == WithholdingAgreementStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(WithholdingAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "withholding agreement", code);
    }

    public double netTotal() {
        return Math.round(((double) limit + threshold) * 100.0) / 100.0;
    }

    public WithholdingAgreement copy() {
        return new WithholdingAgreement(code, name, threshold, title, limit, segment, category, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
