package com.acme.finance.regreport.attestation.milestone;

import com.acme.finance.kit.text.Text;

/** A attestation digest. Its code is unique within a tenant. */
public final class AttestationDigest {
    private final String code;
    private String title;
    private String externalRef;
    private final double weight;
    private int revision;
    private AttestationDigestStatus status;

    public AttestationDigest(
            String code,
            String title,
            String externalRef,
            double weight,
            int revision,
            AttestationDigestStatus status) {
        this.code = code;
        this.title = title;
        this.externalRef = externalRef;
        this.weight = weight;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getWeight() {
        return weight;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public AttestationDigestStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationDigestStatus status) {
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

    public boolean canMoveTo(AttestationDigestStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == AttestationDigestStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(AttestationDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedValue() {
        return Math.round((weight - (double) revision) * 100.0) / 100.0;
    }

    public AttestationDigest copy() {
        return new AttestationDigest(code, title, externalRef, weight, revision, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
