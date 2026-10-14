package com.acme.finance.investor.commitment.audit;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A commitment claim as the commitment team keeps it. */
public final class CommitmentClaim {
    private String code;
    private final String title;
    private double ceiling;
    private double principal;
    private int createdAt;
    private final List<String> tags;
    private final String ownerId;
    private int bookingDate;
    private CommitmentClaimStatus status;

    public CommitmentClaim(
            String code,
            String title,
            double ceiling,
            double principal,
            int createdAt,
            List<String> tags,
            String ownerId,
            int bookingDate,
            CommitmentClaimStatus status) {
        this.code = code;
        this.title = title;
        this.ceiling = ceiling;
        this.principal = principal;
        this.createdAt = createdAt;
        this.tags = tags;
        this.ownerId = ownerId;
        this.bookingDate = bookingDate;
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

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public CommitmentClaimStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentClaimStatus status) {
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

    public boolean canMoveTo(CommitmentClaimStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CommitmentClaimStatus.GRANTED;
            }
            case GRANTED -> {
                return next == CommitmentClaimStatus.EXPIRED;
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

    public void moveTo(CommitmentClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveTotal() {
        return Math.round(ceiling * (double) bookingDate * 100.0) / 100.0;
    }

    public CommitmentClaim copy() {
        return new CommitmentClaim(code, title, ceiling, principal, createdAt, tags, ownerId, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
