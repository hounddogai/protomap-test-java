package com.acme.finance.fpna.allocation.window;

import com.acme.finance.kit.text.Text;

/** A capped allocation draft. Its code is unique within a tenant. */
public final class CappedAllocationDraft {
    private String code;
    private final String title;
    private int revision;
    private final double minimum;
    private final double interestRate;
    private String segment;
    private String phone;
    private CappedAllocationDraftStatus status;

    public CappedAllocationDraft(
            String code,
            String title,
            int revision,
            double minimum,
            double interestRate,
            String segment,
            String phone,
            CappedAllocationDraftStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.minimum = minimum;
        this.interestRate = interestRate;
        this.segment = segment;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public CappedAllocationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(CappedAllocationDraftStatus status) {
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

    public boolean canMoveTo(CappedAllocationDraftStatus next) {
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
                return next == CappedAllocationDraftStatus.REVOKED || next == CappedAllocationDraftStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == CappedAllocationDraftStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CappedAllocationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped allocation draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedLoad() {
        return Math.round(minimum * interestRate * 100.0) / 100.0;
    }

    public CappedAllocationDraft copy() {
        return new CappedAllocationDraft(code, title, revision, minimum, interestRate, segment, phone, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
